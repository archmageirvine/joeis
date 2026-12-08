package irvine.oeis.a122;

import irvine.oeis.a166.A166900;
import irvine.oeis.triangle.IterationNumeratorTriangle;

/**
 * A122890 Triangle, read by rows, where the g.f. of row n divided by (1-x)^n yields the g.f. of column n in the triangle A122888, for n&gt;=1.
 * triangle A122888, for n&gt;=1.
 * @author Gregory Morse
 */
public class A122890 extends IterationNumeratorTriangle {

  /** Construct the sequence. */
  public A122890() {
    super(0, new A166900(), 0);
  }
}
