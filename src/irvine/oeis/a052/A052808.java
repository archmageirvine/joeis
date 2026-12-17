package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052808 E.g.f.: -log(1-x+log(1-x)).
 * @author Sean A. Irvine
 */
public class A052808 extends EgfSequence {

  /** Construct the sequence. */
  public A052808() {
    super(0, "-log(((1-x)+log((1-x))))");
  }
}
