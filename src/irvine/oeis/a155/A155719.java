package irvine.oeis.a155;

import irvine.oeis.a039.A039757;
import irvine.oeis.transform.PairTransformSequence;
import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A155719 Triangle t(n,m)=A039757(n,m)+A039757(n,n-m) read by rows.
 * @author Gregory Morse
 */
public class A155719 extends PairTransformSequence {

  /** Construct the sequence. */
  public A155719() {
    super(0, new A039757(), new ReversedRowTriangle(new A039757()), (n, u, v) -> u.add(v));
  }
}
