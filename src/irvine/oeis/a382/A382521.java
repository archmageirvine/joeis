package irvine.oeis.a382;

import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A382521 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where n unlabeled objects are distributed into k containers of three kinds. Containers may be left empty.
 * @author Gregory Morse
 */
public class A382521 extends ReversedRowTriangle {

  /** Construct the sequence. */
  public A382521() {
    super(new A382343());
  }
}
