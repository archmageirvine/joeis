package irvine.oeis.a106;

import irvine.oeis.MultisetComponents;
import irvine.oeis.a000.A000669;

/**
 * A106240 Triangle read by rows: T(n,m) = number of unlabeled cographs on n nodes with m connected components.
 * @author Gregory Morse
 */
public class A106240 extends MultisetComponents {

  /** Construct the sequence. */
  public A106240() {
    super(1, new A000669());
  }
}
