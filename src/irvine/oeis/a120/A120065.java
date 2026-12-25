package irvine.oeis.a120;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120065 Number of permutations on 1..n where gcd(s_i,n) = gcd(i,n). Also Product_{d divides n} phi(d)!.
 * @author Gregory Morse
 */
public class A120065 extends LambdaSequence {

  /** Construct the sequence. */
  public A120065() {
    super(1, n -> Arrays.stream(Jaguar.factor(n).divisors())
      .map(d -> Functions.FACTORIAL.z(Functions.PHI.z(d))).reduce(Z.ONE, Z::multiply));
  }
}
