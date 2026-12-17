package irvine.oeis.a376;

import irvine.oeis.gf.EgfSequence;

/**
 * A376544 a(n) is the number of singleton commuting ordered set partitions.
 * @author Georg Fischer
 */
public class A376544 extends EgfSequence {

  /** Construct the sequence. */
  public A376544() {
    super(0, "exp(x)/(1-(exp(x)*((exp(x)-x)-1)))");
  }
}
