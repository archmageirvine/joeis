package irvine.oeis.a005;

import irvine.oeis.PrependSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001034;

/**
 * A005180 Orders of simple groups.
 * @author Gregory Morse
 */
public class A005180 extends PrependSequence {

  /** Construct the sequence. */
  public A005180() {
    super(1, new UnionSequence(new A000040(), new A001034()), 1L);
  }
}
