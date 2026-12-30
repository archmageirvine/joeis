package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A342378 List of numbers whose binary expansion is an instance of the Zimin pattern ABA.
 * @author Gregory Morse
 */
public class A342378 extends FilterSequence {

  private static boolean is(final Z n) {
    final String s = n.toString(2);
    for (int k = 1; 2 * k < s.length(); ++k) {
      if (s.endsWith(s.substring(0, k))) {
        return true;
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A342378() {
    super(1, new A000027(), A342378::is);
  }
}
