package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A230606 Numbers n such that sigma(n) = k*(n+1) for some integer k.
 * @author Gregory Morse
 */
public class A230606 extends FilterSequence {

  /** Construct the sequence. */
  public A230606() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(1, n).mod(n.add(1)).equals(Z.valueOf(0)));
  }
}
