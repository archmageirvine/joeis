package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052824 A simple grammar: cycles of pairs of cycles.
 * @author Sean A. Irvine
 */
public class A052824 extends EgfSequence {

  /** Construct the sequence. */
  public A052824() {
    super(0, "-log(1+(-(log((1-x))^2)))");
  }
}
