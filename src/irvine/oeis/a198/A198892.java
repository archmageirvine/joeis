package irvine.oeis.a198;

import irvine.oeis.gf.SparseTriangularEgfSequence;

/**
 * A198892 E.g.f.: 1/[ Sum_{n&gt;=0} (-x)^(n*(n+1)/2) / A000178(n) ] where A000178(n) = Product_{k=1..n} k!.
 * @author Gregory Morse
 */
public class A198892 extends SparseTriangularEgfSequence {

  /** Construct the sequence. */
  public A198892() {
    super(Kind.SUPERFACTORIAL);
  }
}
