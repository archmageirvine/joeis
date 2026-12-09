package irvine.oeis.a213;

import irvine.oeis.transform.BlockLengthTransform;

/**
 * A213711 a(n) = minimal k for which A218600(k) &gt;= n.
 * @author Gregory Morse
 */
public class A213711 extends BlockLengthTransform {

  /** Construct the sequence. */
  public A213711() {
    super(new A213709(), Mode.BLOCK_NUMBER);
  }
}
