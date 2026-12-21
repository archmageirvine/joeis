package irvine.oeis.a265;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A265166 Numbers n such that 2^n-1 and 5^n-1 are coprime.
 * @author Gregory Morse
 */
public class A265166 extends FilterSequence {

  /** Construct the sequence. */
  public A265166() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.GCD.z(Z.valueOf(2).pow(n).subtract(1), Z.valueOf(5).pow(n)
        .subtract(1)).equals(Z.valueOf(1)));
  }
}
