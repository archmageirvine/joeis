package irvine.oeis.a300;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A300836 a(n) is the total number of terms (1-digits) in Zeckendorf representation of all proper divisors of n.
 * @author Gregory Morse
 */
public class A300836 extends LambdaSequence {

  /** Construct the sequence. */
  public A300836() {
    super(1, n -> Z.valueOf(Arrays.stream(Jaguar.factor(n).divisors()).map(Zeckendorf::encode).mapToLong(Z::bitCount).sum() - Zeckendorf.encode(Z.valueOf(n)).bitCount()));
  }
}
