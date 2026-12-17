package irvine.oeis.a199;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a050.A050278;

/**
 * A199631 Numbers having each digit once and whose cube has each digit three times.
 * @author Georg Fischer, Gregory Morse
 */
public class A199631 extends FiniteSequence {

  private static boolean isBalanced(final String s, final int power, final int digits) {
    if (s.length() != power * digits) {
      return false;
    }
    final int[] counts = new int[10];
    for (int i = 0; i < s.length(); ++i) {
      final int d = s.charAt(i) - '0';
      if (d < 10 - digits || ++counts[d] > power) {
        return false;
      }
    }
    return true;
  }

  protected A199631(final Sequence seq, final int digits, final int power) {
    super(1, FINITE, new Z[0]);
    final Z limit = Z.TEN.pow(digits);
    for (Z n; (n = seq.next()) != null && n.compareTo(limit) < 0; ) {
      if (isBalanced(n.pow(power).toString(), power, digits)) {
        add(n);
      }
    }
  }

  protected A199631(final int power) {
    this(new A050278(), 10, power);
  }

  /** Construct the sequence. */
  public A199631() {
    this(3);
  }
}
