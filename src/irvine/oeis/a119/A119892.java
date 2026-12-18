package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a046.A046704;

/**
 * A119892 Prime quartet leaders: largest number of a prime quartet.
 * @author Georg Fischer
 */
public class A119892 extends FilterSequence {

  /** Construct the sequence. */
  public A119892() {
    super(1, new A046704(), A119892::is);
  }

  private static boolean is(final Z p) {
    final Z s = Functions.DIGIT_SUM.z(p);
    final Z t = Functions.DIGIT_SUM.z(s);
    final Z u = Functions.DIGIT_SUM.z(t);
    return t.compareTo(Z.TEN) >= 0 && t.isProbablePrime() && u.compareTo(Z.TEN) < 0 && u.isProbablePrime();
  }
}
