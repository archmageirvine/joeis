package irvine.oeis.a251;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.triangle.LambdaArray;

/**
 * A251722 Square array of permutations: A(row,col) = A249822(row+1, A249821(row, col)), read by antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A251722 extends LambdaArray {

  /** Construct the sequence. */
  public A251722() {
    this(new EratosthenesFactorization());
  }

  private A251722(final EratosthenesFactorization model) {
    super(1, 1, 1, -1, (r, c) -> {
      final Z column = model.column(model.entry(r, Z.valueOf(c), false), true);
      return model.sieveColumn(r + 1, model.entry(r + 1, column, true));
    });
  }
}
