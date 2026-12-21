package irvine.oeis.a153;

import irvine.oeis.a004.A004736;
import irvine.oeis.triangle.VectorProduct;

/**
 * A153583 Convolution triangle by rows, A004736 * (A153582 * 0^(n-k)).
 * @author Gregory Morse
 */
public class A153583 extends VectorProduct {

  /** Construct the sequence. */
  public A153583() {
    super(0, new A004736(), new A153582());
  }
}
