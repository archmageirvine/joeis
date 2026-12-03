package irvine.oeis.a091;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A091228 Smallest m &gt;= n, such that m is irreducible when interpreted as GF(2)[X]-polynomial.
 * @author Gregory Morse
 */
public class A091228 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091228() {
    super(0, new A001477(), BinaryPolynomialTransforms::nextIrreducible);
  }
}
