package irvine.oeis.a336;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A336352 Number of prime divisors of sigma(n) that are larger than the largest prime factor of n; a(1) = 0.
 * @author Gregory Morse
 */
public class A336352 extends LambdaSequence {

  /** Construct the sequence. */
  public A336352() {
    super(1, n -> {
      final Z largest = Functions.GPF.z(n);
      return Z.valueOf(Arrays.stream(Jaguar.factor(Functions.SIGMA1.z(n)).toZArray()).filter(p -> p.compareTo(largest) > 0).count());
    });
  }
}
