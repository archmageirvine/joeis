package irvine.oeis.a280;

import irvine.math.lattice.GridTriangleBoxes;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A280652 Triangle read by rows: T(n,k), n&gt;=k&gt;=1, is the number of obtuse triangles with integer coordinates that have a bounding box of size n X k.
 * @author Gregory Morse
 */
public class A280652 extends LambdaTriangle {

  /** Construct the sequence. */
  public A280652() {
    super(1, 1, 1, GridTriangleBoxes::obtuse);
  }
}
