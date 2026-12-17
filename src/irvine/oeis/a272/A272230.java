package irvine.oeis.a272;

import irvine.oeis.gf.EgfSequence;

/**
 * A272230 E.g.f.: 2*exp(x)/(exp(2*x)+1+2*x).
 *
 * E.g.f.: 2*exp(x)/(exp(2*x)+1+2*x)
 * @author Georg Fischer
 */
public class A272230 extends EgfSequence {

  /** Construct the sequence. */
  public A272230() {
    super(0, "(2*exp(x))/((exp((2*x))+1)+(2*x))");
  }
}
