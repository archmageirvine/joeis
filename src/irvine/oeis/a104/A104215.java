package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001359;

/**
 * A104215 Numbers n such that the sum of the digits of the n-th lower twin prime is a lower twin prime.
 * @author Gregory Morse
 */
public class A104215 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A104215() {
    super(1, 1, new A001359(), n -> {
      final Z s = Functions.DIGIT_SUM.z(n);
      // The OEIS program tests upper membership first, so 5 is excluded here.
      return !Z.FIVE.equals(s) && s.isProbablePrime() && s.add(2).isProbablePrime();
    });
  }
}
