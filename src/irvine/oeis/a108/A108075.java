package irvine.oeis.a108;

import irvine.oeis.a071.A071945;
import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A108075 Triangle in A071945 with rows reversed.
 * @author Gregory Morse
 */
public class A108075 extends ReversedRowTriangle {

  /** Construct the sequence. */
  public A108075() {
    super(new A071945());
  }
}
