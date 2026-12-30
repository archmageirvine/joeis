package irvine.oeis.a280;

import irvine.oeis.a106.A106534;
import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A280470 Triangle A106534 with reversed rows.
 * @author Gregory Morse
 */
public class A280470 extends ReversedRowTriangle {

  /** Construct the sequence. */
  public A280470() {
    super(new A106534());
  }
}
