package irvine.oeis.a224;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a193.A193138;

/**
 * A224450 Numbers that are the primitive sum of two nonzero squares in exactly one way.
 * @author Gregory Morse
 */
public class A224450 extends PrependSequence {

  /** Construct the sequence. */
  public A224450() {
    super(1, new FilterPositionSequence(3, new A193138(), 1), Z.TWO);
  }
}
