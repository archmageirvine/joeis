package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052826 A simple grammar: product of cycles and cycles of cycles.
 * @author Sean A. Irvine
 */
public class A052826 extends EgfSequence {

  /** Construct the sequence. */
  public A052826() {
    super(0, "log(-1/(-1+x))*log(-1/(-1+log(-1/(-1+x))))");
  }
}
