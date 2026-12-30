package irvine.oeis.a231;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A231536 Triangular array read by rows.  T(n,k) is the number of functions f:{1,2,...,n}-&gt;{1,2,...,n} whose functional digraph has exactly k nodes such that no nonrecurrent element is mapped into it.  n &gt;= 1, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A231536 extends LambdaTriangle {

  /** Construct the sequence. */
  public A231536() {
    super(1, 1, 1, (n, k) -> Functions.FALLING_FACTORIAL.z(n, n - k).multiply(Integers.SINGLETON.sum(1, k,
      j -> Functions.FALLING_FACTORIAL.z(n - 1, j - 1).multiply(j).multiply(Functions.STIRLING2.z(n - j, n - k)))));
  }
}
