package irvine.oeis.a333;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A333618
 * @author Gregory Morse
 */
public class A333618 extends LambdaSequence {

  /** Construct the sequence. */
  public A333618() {
    super(1, n -> Z.valueOf(Arrays.stream(Jaguar.factor(n).divisors()).map(Zeckendorf::dual).mapToLong(Z::bitCount).sum()));
  }
}
