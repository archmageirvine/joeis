package irvine.oeis.a383;

import irvine.oeis.triangle.ColoredPartitionTriangle;
import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A383353 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where n 2-colored objects are distributed into k containers of two kinds. Containers may be left empty.
 * @author Gregory Morse
 */
public class A383353 extends ReversedRowTriangle {

  /** Construct the sequence. */
  public A383353() {
    super(new ColoredPartitionTriangle(i -> 2L * i));
  }
}
