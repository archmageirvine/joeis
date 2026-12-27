package irvine.oeis.a128;

import irvine.oeis.transform.InverseMobiusTransformSequence;

/**
 * A128382 Inverse Moebius transform operation performed 24 times on A000594: A051731^24 * A000594.
 * @author Gregory Morse
 */
public class A128382 extends A128379 {

  /** Construct the sequence. */
  public A128382() {
    super(1, 24, seq -> new InverseMobiusTransformSequence(seq, 0).skip());
  }
}
