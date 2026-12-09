package irvine.oeis.a251;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.triangle.LambdaArray;

/**
 * A251721 Square array of permutations: A(row,col) = A249822(row, A249821(row+1, col)), read by antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A251721 extends LambdaArray {

  /** Construct the sequence. */
  public A251721() {
    this(new EratosthenesFactorization());
  }

  private A251721(final EratosthenesFactorization model) {
    super(1, 1, 1, -1, (r, c) -> {
      final Z column = model.column(model.entry(r + 1, Z.valueOf(c), false), true);
      return model.sieveColumn(r, model.entry(r, column, true));
    });
  }
}
