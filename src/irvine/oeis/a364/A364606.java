package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A364606 Numbers k such that the average digit of 2^k is an integer.
 * @author Gregory Morse
 */
public class A364606 extends FilterSequence {

  /** Construct the sequence. */
  public A364606() {
    super(1, new A001477(), k -> {
      final Z t = Z.TWO.pow(k);
      return Functions.DIGIT_SUM.z(t).mod(Functions.DIGIT_LENGTH.i(t)) == 0;
    });
  }
}
