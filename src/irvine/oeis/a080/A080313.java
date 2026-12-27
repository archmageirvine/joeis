package irvine.oeis.a080;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.lisp.SExpression;
import irvine.math.z.Z;

/**
 * A080313 Breadth-first-wise A014486-like encoding of A080299-trees.
 * @author Gregory Morse
 */
public class A080313 extends A080299 {

  @Override
  public Z next() {
    final Queue<SExpression> queue = new ArrayDeque<>();
    queue.add(SExpression.binexp2pars(super.next()));
    Z code = Z.ZERO;
    while (!queue.isEmpty()) {
      final SExpression t = queue.remove();
      code = code.multiply2();
      if (t.isPair()) {
        code = code.add(1);
        queue.add(t.car());
        queue.add(t.cdr());
      }
    }
    return code.divide2();
  }
}
