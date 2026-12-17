package irvine.math.graph;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class MatulaTreePolynomialTest extends TestCase {

  public void testVertexSets() {
    for (int n = 1; n <= 50; ++n) {
      final MatulaTree.Node[] nodes = new MatulaTree(n).nodes().toArray(MatulaTree.Node[]::new);
      final int[] adj = new int[nodes.length];
      for (int i = 1; i < nodes.length; ++i) {
        final int parent = Arrays.asList(nodes).indexOf(nodes[i].parent());
        adj[i] |= 1 << parent;
        adj[parent] |= 1 << i;
      }
      final int end = 1 << nodes.length;
      int independent = 0;
      int dominating = 0;
      int maximal = 0;
      for (int mask = 0; mask < end; ++mask) {
        int near = 0;
        for (int j = 0; j < nodes.length; ++j) {
          if ((mask & (1 << j)) != 0) {
            near |= adj[j];
          }
        }
        if ((mask & near) == 0) {
          ++independent;
        }
        if ((mask | near) == end - 1) {
          ++dominating;
          if ((mask & near) == 0) {
            ++maximal;
          }
        }
      }
      assertEquals(Z.valueOf(independent), MatulaTreePolynomial.INDEPENDENT.total(n));
      assertEquals(Z.valueOf(dominating), MatulaTreePolynomial.DOMINATING.total(n));
      assertEquals(Z.valueOf(maximal), MatulaTreePolynomial.MAXIMAL_INDEPENDENT.total(n));
    }
  }
}
