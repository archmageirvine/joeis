package irvine.oeis.a206;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.graph.MatulaTree.Node;
import irvine.math.z.Z;
import irvine.oeis.recur.MatulaTreeRows;

/**
 * A206495 Irregular triangle read by rows: row n contains in nondecreasing order the Matula-Goebel numbers of the elements of N(t), where t is the rooted tree with Matula-Goebel number n and N is the natural growth operator.
 * @author Gregory Morse
 */
public class A206495 extends MatulaTreeRows {

  /** Construct the sequence. */
  public A206495() {
    super(1, tree -> row(tree.root()));
  }

  private static List<Z> row(final Node root) {
    final List<Z> result = grow(root);
    result.sort(Z::compareTo);
    return result;
  }

  private static List<Z> grow(final Node root) {
    final Z n = Z.valueOf(root.number());
    final List<Z> result = new ArrayList<>();
    result.add(n.multiply2());
    for (final Node child : root.children()) {
      final Z remainder = n.divide(Functions.PRIME.z(child.number()));
      for (final Z g : grow(child)) {
        result.add(remainder.multiply(Functions.PRIME.z(g)));
      }
    }
    return result;
  }
}
