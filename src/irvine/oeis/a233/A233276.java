package irvine.oeis.a233;

import irvine.oeis.DirectSequence;
import irvine.oeis.a005.A005187;
import irvine.oeis.a055.A055938;
import irvine.oeis.transform.BinaryTreeDecodingSequence;

/**
 * A233276 a(0)=0, a(1)=1, after which a(2n) = A005187(1+a(n)), a(2n+1) = A055938(a(n)).
 * @author Gregory Morse
 */
public class A233276 extends BinaryTreeDecodingSequence {

  /** Construct the sequence. */
  public A233276() {
    super(0, new A005187(), DirectSequence.create(new A055938()));
  }
}
