package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A256387 Numbers n such that no prime can be the arithmetic mean of 2 semiprimes whose difference is 2*n.
 * @author Gregory Morse
 */
public class A256387 extends FilterSequence {

  /** Construct the sequence. */
  public A256387() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n ->
      (!n.add(4).isProbablePrime()) || !Functions.BIG_OMEGA.z(n.multiply(2).add(4)).equals(Z.valueOf(2)));
  }
}
