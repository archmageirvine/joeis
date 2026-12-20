package irvine.oeis.a221;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A221492 Number of tangled bicolored graphs on n unlabeled vertices.
 * @author Sean A. Irvine
 */
public class A221492 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A221492() {
    super(0, "1-2*x-1/A049312(x)");
  }
}
