package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A230654 Numbers n such that tau(n+1) - tau(n) = 4, where tau(n) = the number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A230654 extends FilterSequence {

  /** Construct the sequence. */
  public A230654() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(0, n).add(4).equals(Functions.SIGMA.z(0, n.add(1))));
  }
}
