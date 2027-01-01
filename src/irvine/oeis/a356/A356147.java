package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001359;

/**
 * A356147 Lower twin primes whose sum of digits is a lower twin prime.
 * @author Gregory Morse
 */
public class A356147 extends FilterSequence {

  /** Construct the sequence. */
  public A356147() {
    super(1, new A001359(), n -> {
      final Z s = Functions.DIGIT_SUM.z(n);
      return s.isProbablePrime() && s.add(2).isProbablePrime();
    });
  }
}
