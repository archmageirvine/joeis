package irvine.oeis.a387;

import java.util.HashMap;

import irvine.math.graph.GracefulLabelings;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A387860 Number of fundamentally different graceful labelings of the n-Pell graph.
 * @author Georg Fischer
 */
public class A387860 extends Sequence1 {

  private int mN = 0;

  private void words(final HashMap<String, Integer> index, final String prefix) {
    if (prefix.length() == mN) {
      index.put(prefix, index.size());
    } else {
      words(index, prefix + '0');
      words(index, prefix + '1');
      if (prefix.length() + 2 <= mN) {
        words(index, prefix + "22");
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    final HashMap<String, Integer> index = new HashMap<>();
    words(index, "");
    final Graph graph = GraphFactory.create(index.size());
    for (final String w : index.keySet()) {
      for (int k = 0; k < mN; ++k) {
        if (w.charAt(k) == '0') {
          graph.addEdge(index.get(w), index.get(w.substring(0, k) + '1' + w.substring(k + 1)));
        } else if (w.startsWith("11", k)) {
          graph.addEdge(index.get(w), index.get(w.substring(0, k) + "22" + w.substring(k + 2)));
        }
      }
    }
    return GracefulLabelings.fundamental(graph);
  }
}
