package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A235646 Primes p such that b=2*p+1 is semiprime, c=2*b+1 is 3-almost prime and d=2*c+1 is 4-almost prime.
 * @author Gregory Morse
 */
public class A235646 extends FilterSequence {

  /** Construct the sequence. */
  public A235646() {
    super(1, new A000040(), n ->
      Functions.BIG_OMEGA.z(n.multiply(2).add(1)).equals(Z.valueOf(2)) && Functions.BIG_OMEGA.z(n
        .multiply(4).add(3)).equals(Z.valueOf(3)) && Functions.BIG_OMEGA.z(n.multiply(8)
        .add(7)).equals(Z.valueOf(4)));
  }
}
