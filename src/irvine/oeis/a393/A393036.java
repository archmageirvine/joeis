package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a387.A387082;

/**
 * A393036 Triangular irregular array: T(n,k) is the number of permutations on n letters with cycle type set [k].
 * @author Gregory Morse
 */
public class A393036 extends A387082 {

  @Override
  protected Z arrangements(final int size) {
    return Functions.FACTORIAL.z(size - 1);
  }
}
