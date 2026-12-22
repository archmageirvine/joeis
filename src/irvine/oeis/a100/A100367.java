package irvine.oeis.a100;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A100367 Even numbers with two prime factors, not counting multiplicity.
 * @author Gregory Morse
 */
public class A100367 extends FilterSequence {

  /** Construct the sequence. */
  public A100367() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(2)), n -> Functions.OMEGA.z(n).equals(Z.valueOf(2)));
  }
}
