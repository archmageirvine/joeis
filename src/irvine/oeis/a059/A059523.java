package irvine.oeis.a059;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A059523 Number of n-element unlabeled ordered T_0-antichains without isolated vertices; number of T_1-hypergraphs (without empty edge and without multiple edges) on n labeled vertices.
 * @author Gregory Morse
 */
public class A059523 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A059523() {
    super(0, new A059052(), Z::divide2);
  }
}
