package irvine.oeis.a005;

import irvine.oeis.Combiner;
import irvine.oeis.a341.A341855;

/**
 * A005027 Number of trivalent maps with n nodes.
 * @author Gregory Morse
 */
public class A005027 extends Combiner {

  /** Construct the sequence. */
  public A005027() {
    super(3, new A005028(), new A341855(), (a, b) -> a.add(b).divide2());
  }
}
