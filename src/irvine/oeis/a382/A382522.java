package irvine.oeis.a382;

import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A382522 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where n unlabeled objects are distributed into k containers of four kinds. Containers may be left empty.
 * @author Gregory Morse
 */
public class A382522 extends ReversedRowTriangle {

  /** Construct the sequence. */
  public A382522() {
    super(new A382344());
  }
}
