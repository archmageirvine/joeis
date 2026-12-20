package irvine.oeis.a347;

import irvine.math.graph.CountDominatingSets;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347507 Number of dominating sets in the odd graph O_n.
 * @author Georg Fischer
 */
public class A347507 extends LambdaSequence {

  /** Construct the sequence. */
  public A347507() {
    super(1, n -> {
      final int k = n.intValue();
      return Z.valueOf(new CountDominatingSets(k == 1 ? GraphFactory.create(1) : GraphFactory.kneser(2 * k - 1, k - 1)).dominating(false));
    });
  }
}
