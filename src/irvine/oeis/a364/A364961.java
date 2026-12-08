package irvine.oeis.a364;

/**
 * A364961 Odd numbers k such that A005940(k) is either k itself or its descendant in Doudna-tree, A005940.
 * @author Gregory Morse
 */
public class A364961 extends DoudnaRankFilter {

  /** Construct the sequence. */
  public A364961() {
    super(Rule.ODD_DESCENDANT);
  }
}
