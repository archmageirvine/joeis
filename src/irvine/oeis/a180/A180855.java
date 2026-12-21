package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A180855 Square array read by antidiagonals: T(m,n) is the Wiener index of the banana tree B(n,k) (n&gt;=1, k&gt;=2). B(n,k) is the graph obtained by taking n copies of a star graph on k nodes and connecting with an edge one leaf of each of these n stars with an additional node.
 * @author Gregory Morse
 */
public class A180855 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A180855() {
    super(1, 1, 2, 1, (n, k) ->
      Z.valueOf(k).subtract(1).multiply(n).multiply(Z.THREE.multiply(n).multiply(k).subtract(Z.TWO
        .multiply(k)).add(2)));
  }
}
