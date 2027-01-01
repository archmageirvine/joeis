package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A179003 Numbers k such that 2^(2*k-1) mod (2*k+1) is prime.
 * @author Gregory Morse
 */
public class A179003 extends FilterSequence {

  /** Construct the sequence. */
  public A179003() {
    super(1, new A000027(), k -> Z.TWO.modPow(k.multiply2().subtract(1), k.multiply2().add(1)).isProbablePrime());
  }
}
