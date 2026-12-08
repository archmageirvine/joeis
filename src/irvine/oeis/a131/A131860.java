package irvine.oeis.a131;

import irvine.oeis.FilterPositionSequence;

/**
 * A131860 Numbers m such that z(m)=(1,1) with z as defined in A131851.
 * @author Gregory Morse
 */
public class A131860 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A131860() {
    super(1, 0, new A131851(), (k, v) -> k > 0 && A131851.realIs(k, 1) && A131851.imaginaryIs(k, 1));
  }
}
