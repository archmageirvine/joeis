package irvine.oeis.a235;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A235035 Numbers n for which A234742(n) = n: numbers n whose binary representation encodes a GF(2)[X]-polynomial such that when its irreducible factors are multiplied together as ordinary integers (with carry-bits), the result is n.
 * such that when its irreducible factors are multiplied together as ordinary integers (with carry-bits), the result
 * is n.
 * @author Gregory Morse
 */
public class A235035 extends FilterSequence {

  /** Construct the sequence. */
  public A235035() {
    super(1, new A001477(), n -> BinaryPolynomialTransforms.ordinaryProduct(n).equals(n));
  }
}
