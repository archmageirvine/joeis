package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a046.A046704;

/**
 * A119891 Prime trio leaders: largest number of a prime trio.
 * @author Gregory Morse
 */
public class A119891 extends FilterSequence {

  /** Construct the sequence. */
  public A119891() {
    super(1, new A046704(), A119891::is);
  }

  private static boolean is(final Z p) {
    final Z s = Functions.DIGIT_SUM.z(p);
    final Z t = Functions.DIGIT_SUM.z(s);
    return s.compareTo(Z.TEN) >= 0 && t.compareTo(Z.TEN) < 0 && t.isProbablePrime();
  }
}
