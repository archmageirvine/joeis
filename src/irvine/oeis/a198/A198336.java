package irvine.oeis.a198;

import java.util.ArrayList;
import java.util.List;

import irvine.math.graph.MatulaTree;
import irvine.math.z.Z;
import irvine.oeis.recur.MatulaTreeRows;

/**
 * A198336 Irregular triangle read by rows: row n is the sequence of Matula-Goebel numbers of the rooted trees obtained from the rooted tree with Matula-Goebel number n by pruning it successively 0,1,2,... times. The operation of pruning consists of the removal of the vertices of degree one, together with their incident vertices.
 * @author Gregory Morse
 */
public class A198336 extends MatulaTreeRows {

  /** Construct the sequence. */
  public A198336() {
    super(1, A198336::prunings);
  }

  private static List<Z> prunings(final MatulaTree tree) {
    final List<Z> result = new ArrayList<>();
    MatulaTree current = tree;
    result.add(Z.valueOf(current.root().number()));
    while (current.size() > 1) {
      final Z value = prune(current.root());
      result.add(value);
      current = new MatulaTree(value.longValueExact());
    }
    return result;
  }
}
