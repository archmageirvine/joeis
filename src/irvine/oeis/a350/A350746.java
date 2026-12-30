package irvine.oeis.a350;

import irvine.oeis.PrependSequence;
import irvine.oeis.a048.A048802;
import irvine.oeis.triangle.LabeledComponentTriangle;

/**
 * A350746 Triangle read by rows: T(n,k) is the number of labeled quasi-loop-threshold graphs on vertex set [n] with k components, for n &gt;= 1 and 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A350746 extends LabeledComponentTriangle {

  /** Construct the sequence. */
  public A350746() {
    super(1, 1, new PrependSequence(1, new A048802().skip(), 2));
  }
}
