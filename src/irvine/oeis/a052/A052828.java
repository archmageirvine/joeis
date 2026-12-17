package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052828 A simple grammar: union of cycles and cycles of cycles.
 * @author Sean A. Irvine
 */
public class A052828 extends EgfSequence {

  /** Construct the sequence. */
  public A052828() {
    super(0, "log(-1/(-1+x))+log(-1/(-1+log(-1/(-1+x))))");
  }
}
