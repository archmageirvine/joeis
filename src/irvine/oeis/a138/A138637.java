package irvine.oeis.a138;

import irvine.oeis.a007.A007530;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138637 Products of prime quadruples.
 * @author Gregory Morse
 */
public class A138637 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138637() {
    super(1, new A007530(), p -> p.multiply(p.add(2)).multiply(p.add(6)).multiply(p.add(8)));
  }
}
