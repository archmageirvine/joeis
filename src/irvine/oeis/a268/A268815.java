package irvine.oeis.a268;

import irvine.oeis.PrependSequence;
import irvine.oeis.a099.A099947;
import irvine.oeis.transform.BinomialTransform;

/**
 * A268815 Number of purely crossing + partitions of [n].
 * @author Gregory Morse
 */
public class A268815 extends PrependSequence {

  /** Construct the sequence. */
  public A268815() {
    super(0, new BinomialTransform(1, new A099947(), 1, true), 1);
  }
}
