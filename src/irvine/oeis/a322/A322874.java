package irvine.oeis.a322;

import irvine.oeis.a007.A007431;
import irvine.oeis.transform.OrdinalTransformSequence;

/**
 * A322874 Ordinal transform of A007431, which is M\u00f6bius transform of Euler phi.
 * @author Gregory Morse
 */
public class A322874 extends OrdinalTransformSequence {

  /** Construct the sequence. */
  public A322874() {
    super(1, new A007431().skip());
  }
}
